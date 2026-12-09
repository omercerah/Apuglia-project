import apiClient from './apiConfig'

export const fetchActivities = async (groupBy) => {
  const params = groupBy.length ? { groupBy: groupBy.join(',') } : {}

  try {
    const response = await apiClient.get('/activities', { params })
    return response.data
  } catch (error) {
    console.error('Error fetching activities:', error)
    throw error
  }
}
